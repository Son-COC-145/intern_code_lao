package com.lao.ads.event.dto.send;


import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TestSendMessage {
    private String id;
    private String name;
    private String description;

}
