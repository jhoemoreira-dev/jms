package com.pltctrl.jms;

import com.pltctrl.jms.Enums.Perfil;
import com.pltctrl.jms.repository.UsuarioRepository;
import com.pltctrl.jms.service.UsuarioService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MvcResult;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:jms_security_tests;MODE=PostgreSQL;DB_CLOSE_DELAY=-1",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "jms.admin.matricula=000001",
        "jms.admin.password=123456"
})
@AutoConfigureMockMvc
class AuthenticationIntegrationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    void loginCorretoAutentica() throws Exception {
        mockMvc.perform(post("/login")
                        .with(csrf())
                        .param("matricula", "000001")
                        .param("senha", "123456"))
                .andExpect(status().isOk());
    }

    @Test
    void loginErradoRetornaNaoAutorizado() throws Exception {
        mockMvc.perform(post("/login")
                        .with(csrf())
                        .param("matricula", "000001")
                        .param("senha", "999999"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void cincoErrosBloqueiamUsuarioTemporariamente() throws Exception {
        usuarioService.criar("222222", "123456", Perfil.COLABORADOR);
        for (int i = 0; i < 5; i++) {
            mockMvc.perform(post("/login")
                            .with(csrf())
                            .param("matricula", "222222")
                            .param("senha", "999999"))
                    .andExpect(status().isUnauthorized());
        }
        mockMvc.perform(post("/login")
                        .with(csrf())
                        .param("matricula", "222222")
                        .param("senha", "123456"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void usuarioDesativadoNaoAutentica() throws Exception {
        var usuario = usuarioService.criar("333333", "123456", Perfil.COLABORADOR);
        usuario.setAtivo(false);
        usuarioRepository.save(usuario);

        mockMvc.perform(post("/login")
                        .with(csrf())
                        .param("matricula", "333333")
                        .param("senha", "123456"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void colaboradorNaoAcessaFuncaoDeAdministrador() throws Exception {
        usuarioService.criar("444444", "123456", Perfil.COLABORADOR);
        MockHttpSession session = new MockHttpSession();
        MvcResult loginResult = mockMvc.perform(post("/login")
                        .session(session)
                        .with(csrf())
                        .param("matricula", "444444")
                        .param("senha", "123456"))
                .andExpect(status().isOk())
                .andReturn();
        MockHttpSession authenticatedSession =
                (MockHttpSession) loginResult.getRequest().getSession(false);

        mockMvc.perform(post("/api/users")
                        .session(authenticatedSession)
                        .with(csrf())
                        .contentType("application/json")
                        .content("{\"matricula\":\"555555\",\"senha\":\"123456\",\"perfil\":\"COLABORADOR\"}"))
                .andExpect(status().isForbidden());
    }
}
