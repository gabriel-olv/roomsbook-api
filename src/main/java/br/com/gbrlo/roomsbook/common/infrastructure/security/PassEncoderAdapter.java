package br.com.gbrlo.roomsbook.common.infrastructure.security;

import br.com.gbrlo.roomsbook.common.domain.service.PassEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class PassEncoderAdapter implements PassEncoder {

    private final PasswordEncoder delegate;

    public PassEncoderAdapter(PasswordEncoder delegate) {
        this.delegate = delegate;
    }

    @Override
    public String encode(String rawPass) {
        return delegate.encode(rawPass);
    }

    @Override
    public boolean matches(String rawPass, String encodedPass) {
        return delegate.matches(rawPass, encodedPass);
    }
}
