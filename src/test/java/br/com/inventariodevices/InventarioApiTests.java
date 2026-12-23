package br.com.inventariodevices;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.WebApplicationContext;
import tools.jackson.databind.ObjectMapper;

@SpringBootTest
@Transactional
@EnabledIfEnvironmentVariable(named = "INVENTARIO_TEST_DB", matches = "true")
class InventarioApiTests {

    @Autowired WebApplicationContext contexto;
    @Autowired ObjectMapper mapper;
    private MockMvc mvc;

    private long cadastrar(String rota, String json) throws Exception {
        String resposta = mvc.perform(post(rota).contentType("application/json").content(json))
                .andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
        long id = mapper.readTree(resposta).get("id").asLong();
        assertTrue(id >= 100, "ID abaixo do inicio da sequencia em " + rota);
        mvc.perform(get(rota + "/" + id)).andExpect(status().isOk());
        mvc.perform(put(rota + "/" + id).contentType("application/json").content(json))
                .andExpect(status().isOk());
        mvc.perform(get(rota)).andExpect(status().isOk());
        return id;
    }

    @Test
    void rejeitaPatrimonioDuplicado() throws Exception {
        mvc = MockMvcBuilders.webAppContextSetup(contexto).build();
        String json = """
                {"nome":"Teste","patrimonio":"INVENTARIO-TESTE-123"}
                """;
        cadastrar("/computadores", json);
        mvc.perform(post("/computadores").contentType("application/json").content(json))
                .andExpect(status().isConflict());
    }

    @Test
    void cicloDoInventario() throws Exception {
        mvc = MockMvcBuilders.webAppContextSetup(contexto).build();
        mvc.perform(post("/computadores").contentType("application/json").content("{}"))
                .andExpect(status().isBadRequest());
        mvc.perform(get("/alunos")).andExpect(status().isNotFound());
        mvc.perform(get("/inventarios?size=101")).andExpect(status().isBadRequest());
        mvc.perform(post("/inventarios").contentType("application/json")
                .content("{\"computadorId\":987654321,\"dataColeta\":\"2026-12-14T14:11:06\"}"))
                .andExpect(status().isBadRequest());
        long pc = cadastrar("/computadores", "{\"nome\":\"REUNIAO\"}");
        long usuario = cadastrar("/usuarios-inventario", "{\"login\":\"teste\",\"dominio\":\"local\"}");
        long setor = cadastrar("/setores", "{\"nome\":\"TI\"}");
        long so = cadastrar("/sistemas-operacionais", "{\"nome\":\"Windows\"}");
        long software = cadastrar("/softwares", "{\"nome\":\"Chrome\"}");
        long inv = cadastrar("/inventarios", """
                {"computadorId":%d,"usuarioId":%d,"setorId":%d,"sistemaOperacionalId":%d,
                 "dataColeta":"2026-12-14T14:11:06","memoriaTotalGb":3.91}
                """.formatted(pc, usuario, setor, so));
        for (String rota : new String[]{"/processadores", "/memorias-ram", "/discos",
                "/monitores", "/mouses", "/teclados", "/inventario-softwares"}) {
            String campo = switch (rota) {
                case "/processadores" -> ",\"nome\":\"Intel\"";
                case "/inventario-softwares" -> ",\"softwareId\":" + software;
                default -> "";
            };
            long id = cadastrar(rota, "{\"inventarioId\":" + inv + campo + "}");
            mvc.perform(get(rota + "?inventarioId=" + inv))
                    .andExpect(jsonPath("$.totalElements").value(1));
            excluir(rota, id);
        }
        mvc.perform(get("/usuarios-inventario").param("busca", "TESTE"))
                .andExpect(jsonPath("$.content[0].id").value(usuario));
        mvc.perform(get("/inventarios").param("busca", "14/12/2026").param("computadorId", Long.toString(pc)))
                .andExpect(jsonPath("$.totalElements").value(1));
        mvc.perform(get("/inventario-softwares").param("busca", "Chrome"))
                .andExpect(status().isOk());
        long outra = cadastrar("/inventarios", """
                {"computadorId":%d,"usuarioId":%d,"dataColeta":"2026-12-15T10:00:00"}
                """.formatted(pc, usuario));
        mvc.perform(get("/computadores/" + pc + "/usuarios"))
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].id").value(usuario));
        excluir("/inventarios", outra);
        mvc.perform(get("/usuarios-inventario/" + usuario + "/computadores"))
                .andExpect(jsonPath("$[0].id").value(pc));
        excluir("/inventarios", inv);
        mvc.perform(get("/computadores/" + pc + "/usuarios"))
                .andExpect(jsonPath("$.length()").value(0));
        excluir("/computadores", pc);
        excluir("/softwares", software);
        excluir("/usuarios-inventario", usuario);
        excluir("/setores", setor);
        excluir("/sistemas-operacionais", so);
    }

    private void excluir(String rota, long id) throws Exception {
        mvc.perform(delete(rota + "/" + id)).andExpect(status().isNoContent());
        mvc.perform(get(rota + "/" + id)).andExpect(status().isNotFound());
    }
}

