package com.example.massage.service.responseDTO;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class ResponseMassageDTO {
    private Long id;
    private String name;
    private Long duration;
    private Integer price;
    private List<String> mastersNames;
    private List<Long> appointmentsIDs;

    @Override
    public String toString() {
        return "ResponseMassageDTO{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", duration=" + duration +
                ", price=" + price +
                ", mastersNames=" + mastersNames +
                '}';
    }
}
