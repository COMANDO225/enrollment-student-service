package com.scotiabank.enrollment.infrastructure.adapter.out.identifier;

import com.github.f4b6a3.ulid.UlidCreator;
import com.scotiabank.enrollment.domain.port.out.IdGenerator;
import org.springframework.stereotype.Component;

@Component
public class UlidGenerator implements IdGenerator {

    @Override
    public String generate() {
        return UlidCreator.getUlid().toString();
    }
}
