package kg.devcats.internlabs.systemraffleaward.prize.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record PrizeCreateRequest (
        @NotBlank @Size(max = 255) String name,
        @NotBlank @Size(max = 1024) String description,
        @NotNull @Min(1) Integer totalLimit
){
  public String getName()          { return name; }
  public String getDescription()   { return description; }
  public Integer getTotalLimit()   { return totalLimit; }
}
