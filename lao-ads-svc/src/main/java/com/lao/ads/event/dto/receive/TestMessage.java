package com.lao.ads.event.dto.receive;

import lombok.*;
import lombok.experimental.FieldNameConstants;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TestMessage {
    private String name;
    private String description;
}
