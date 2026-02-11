package com.alura.forohub.controller;

import com.alura.forohub.domain.curso.Curso;
import com.alura.forohub.domain.curso.CursoRepository;
import com.alura.forohub.domain.topico.DatosRegistroTopico;
import com.alura.forohub.domain.topico.Topico;
import com.alura.forohub.domain.topico.TopicoRepository;
import com.alura.forohub.domain.usuario.Usuario;
import com.alura.forohub.domain.usuario.UsuarioRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.AutoConfigureJsonTesters;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.json.JacksonTester;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import com.alura.forohub.domain.curso.Curso;
import com.alura.forohub.domain.curso.CursoRepository;
import com.alura.forohub.domain.topico.*;
import com.alura.forohub.domain.usuario.Usuario;
import com.alura.forohub.domain.usuario.UsuarioRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.AutoConfigureJsonTesters;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.json.JacksonTester;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

@SpringBootTest
@AutoConfigureMockMvc
@AutoConfigureJsonTesters
class TopicoControllerTest {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private JacksonTester<DatosRegistroTopico> datosRegistroTopicoJson;

    @Autowired
    private JacksonTester<DatosRegistroTopico> jsonRegistro;

    @MockBean
    private TopicoRepository topicoRepository;

    @MockBean
    private UsuarioRepository usuarioRepository;

    @MockBean
    private CursoRepository cursoRepository;

    @Autowired
    private JacksonTester<DatosRespuestaTopico> datosRespuestaTopicoJson;


    @Test
    @DisplayName("Debería retornar HTTP 400 cuando la request no tiene datos")
    @WithMockUser
    void registrarTopico_escenario1() throws Exception {
        var response = mvc.perform(post("/topicos"))
                .andReturn().getResponse();

        assertThat(response.getStatus()).isEqualTo(HttpStatus.BAD_REQUEST.value());
    }

    @Test
    @DisplayName("Debe devolver http 201 cuando los datos son válidos")
    @WithMockUser
    void registrarTopico_escenario2() throws Exception {
        var datosRegistro = new DatosRegistroTopico("Título de prueba", "Mensaje de prueba", 1L, 1L);

        var usuario = new Usuario();
        usuario.setId(1L);
        usuario.setNombre("Juan Pérez");
        usuario.setEmail("juan@email.com");

        var curso = new Curso();
        curso.setId(1L);
        curso.setNombre("Spring Boot");

        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        when(cursoRepository.findById(1L)).thenReturn(Optional.of(curso));
        when(topicoRepository.existsByTituloAndMensaje(any(), any())).thenReturn(false);

        when(topicoRepository.save(any(Topico.class))).thenAnswer(invocation -> {
            Topico topico = invocation.getArgument(0);
            topico.setId(1L); // Asignamos ID manualmente
            return topico;
        });

        var response = mvc.perform(post("/topicos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonRegistro.write(datosRegistro).getJson())
                        .characterEncoding("UTF-8")) // SOLUCIÓN CLAVE 2: Forzar UTF-8
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));

        response.andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.titulo").value("Título de prueba"))
                .andExpect(jsonPath("$.mensaje").value("Mensaje de prueba"))
                .andExpect(jsonPath("$.status").value("ABIERTO"))
                .andExpect(jsonPath("$.fechaCreacion").exists());
    }

    @Test
    @DisplayName("Debería retornar HTTP 400 cuando intenta crear tópico duplicado")
    @WithMockUser
    void registrarTopico_escenario3() throws Exception {
        var datosRegistro = new DatosRegistroTopico(
                "Título duplicado",
                "Mensaje duplicado",
                1L,
                1L
        );

        when(topicoRepository.existsByTituloAndMensaje(any(), any())).thenReturn(true);

        var response = mvc.perform(
                post("/topicos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(datosRegistroTopicoJson.write(datosRegistro).getJson())
        ).andReturn().getResponse();

        assertThat(response.getStatus()).isEqualTo(HttpStatus.BAD_REQUEST.value());
    }
}
