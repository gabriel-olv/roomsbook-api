package br.com.gbrlo.roomsbook.security.infrastructure.transactional;

import br.com.gbrlo.roomsbook.common.domain.service.PassEncoder;
import br.com.gbrlo.roomsbook.security.application.usecase.AuthenticationUseCase;
import br.com.gbrlo.roomsbook.security.domain.model.AuthenticationUser;
import br.com.gbrlo.roomsbook.security.domain.repository.AuthenticationCredentialRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class TransactionalAuthenticationUseCase extends AuthenticationUseCase {

    public TransactionalAuthenticationUseCase(AuthenticationCredentialRepository authenticationCredentialRepository,
                                              PassEncoder passEncoder) {
        super(authenticationCredentialRepository, passEncoder);
    }

    @Override
    @Transactional(readOnly = true)
    public AuthenticationUser execute(String email, String rawPassword) {
        return super.execute(email, rawPassword);
    }
}
