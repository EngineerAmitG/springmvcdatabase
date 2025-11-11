package entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.validation.Valid;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.Pattern;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Food {
    @Id
    @Pattern(regexp = "^(?=.{2,50}$)[A-Za-z]+(?:[ .'-][A-Za-z]+)*$", message = "Name must be 2-50 character and spacial character is space,dot,apostrophe,hyphen contain")
    private String name;
    @Pattern(regexp = "^(?=.{2,80}$)[A-Za-z]+(?:[ .'-][A-Za-z]+)*$", message = "Name must be 5-80 character and spacial character is space,dot,apostrophe,hyphen contain")
    private String type;
    @Max(value = 1000, message = "Price should be lessthen or equal ")
    @Min(value = 100, message = "Price should be graterthen or equal ")
    private double price;

}
