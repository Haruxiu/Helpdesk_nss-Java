package cz.cvut.fel.ear.helpdesk.dto.modelDto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * Base Data Transfer Object (DTO) class that includes common fields
 */
@Getter
@Setter
public abstract class BaseDto implements Serializable {
    private Long id;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
}
