package com.sicredi.channel.adapter.in.web;

import com.sicredi.channel.adapter.in.web.dto.request.CreatePreferenciaRequest;
import com.sicredi.channel.adapter.in.web.dto.request.EmailRequest;
import com.sicredi.channel.adapter.in.web.dto.request.UpdatePreferenciaRequest;
import com.sicredi.channel.adapter.in.web.dto.response.PreferenciaResponse;
import com.sicredi.channel.domain.model.CanalComunicacao;
import com.sicredi.channel.domain.model.Preferencia;
import com.sicredi.channel.domain.model.PreferenciaEmail;
import com.sicredi.channel.domain.port.in.CreatePreferenciaUseCase;
import com.sicredi.channel.domain.port.in.DeletePreferenciaUseCase;
import com.sicredi.channel.domain.port.in.GetPreferenciaUseCase;
import com.sicredi.channel.domain.port.in.ListPreferenciaUseCase;
import com.sicredi.channel.domain.port.in.UpdatePreferenciaUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/preferencias")
@Tag(name = "Preferências", description = "Gerenciamento de preferências de canal de comunicação")
public class PreferenciaController {

    private final CreatePreferenciaUseCase createUseCase;
    private final GetPreferenciaUseCase getUseCase;
    private final UpdatePreferenciaUseCase updateUseCase;
    private final DeletePreferenciaUseCase deleteUseCase;
    private final ListPreferenciaUseCase listUseCase;

    public PreferenciaController(CreatePreferenciaUseCase createUseCase,
                                 GetPreferenciaUseCase getUseCase,
                                 UpdatePreferenciaUseCase updateUseCase,
                                 DeletePreferenciaUseCase deleteUseCase,
                                 ListPreferenciaUseCase listUseCase) {
        this.createUseCase = createUseCase;
        this.getUseCase = getUseCase;
        this.updateUseCase = updateUseCase;
        this.deleteUseCase = deleteUseCase;
        this.listUseCase = listUseCase;
    }

    @PostMapping
    @Operation(summary = "Cria uma nova preferência de canal")
    @ApiResponse(responseCode = "201", description = "Preferência criada com sucesso")
    @ApiResponse(responseCode = "400", description = "Payload inválido")
    public ResponseEntity<PreferenciaResponse> create(@Valid @RequestBody CreatePreferenciaRequest request) {
        Preferencia domain = toDomain(request.preferenciaCanalComunicacao(), request.emails());
        Preferencia created = createUseCase.execute(domain);
        return ResponseEntity.status(HttpStatus.CREATED).body(PreferenciaResponse.from(created));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca uma preferência por ID")
    @ApiResponse(responseCode = "200", description = "Preferência encontrada")
    @ApiResponse(responseCode = "404", description = "Preferência não encontrada")
    public ResponseEntity<PreferenciaResponse> getById(@PathVariable Long id) {
        Preferencia found = getUseCase.execute(id);
        return ResponseEntity.ok(PreferenciaResponse.from(found));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza uma preferência existente")
    @ApiResponse(responseCode = "200", description = "Preferência atualizada com sucesso")
    @ApiResponse(responseCode = "400", description = "Payload inválido")
    @ApiResponse(responseCode = "404", description = "Preferência não encontrada")
    public ResponseEntity<PreferenciaResponse> update(@PathVariable Long id,
                                                      @Valid @RequestBody UpdatePreferenciaRequest request) {
        Preferencia domain = toDomain(request.preferenciaCanalComunicacao(), request.emails());
        Preferencia updated = updateUseCase.execute(id, domain);
        return ResponseEntity.ok(PreferenciaResponse.from(updated));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remove uma preferência")
    @ApiResponse(responseCode = "200", description = "Preferência removida com sucesso")
    @ApiResponse(responseCode = "404", description = "Preferência não encontrada")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        deleteUseCase.execute(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    @Operation(summary = "Lista todas as preferências")
    @ApiResponse(responseCode = "200", description = "Lista de preferências")
    public ResponseEntity<List<PreferenciaResponse>> listAll() {
        List<PreferenciaResponse> responses = listUseCase.execute().stream()
                .map(PreferenciaResponse::from)
                .toList();
        return ResponseEntity.ok(responses);
    }

    private Preferencia toDomain(CanalComunicacao canal,
                                 List<EmailRequest> emailRequests) {
        Preferencia preferencia = new Preferencia();
        preferencia.setCanal(canal);

        List<PreferenciaEmail> emails = new ArrayList<>();
        if (emailRequests != null) {
            for (var emailReq : emailRequests) {
                PreferenciaEmail email = new PreferenciaEmail();
                email.setEmail(emailReq.email());
                email.setTipo(emailReq.tipo());
                email.setVerificado(emailReq.verificado() != null ? emailReq.verificado() : false);
                emails.add(email);
            }
        }
        preferencia.setEmails(emails);
        return preferencia;
    }
}
