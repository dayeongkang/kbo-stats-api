package kbo.player;



import jakarta.validation.constraints.Max;

import jakarta.validation.constraints.Min;

import jakarta.validation.constraints.NotBlank;

import jakarta.validation.constraints.NotNull;

import jakarta.validation.constraints.Past;



import java.time.LocalDate;



public record PlayerUpdateRequest(

        @NotBlank(message = "이름은 필수입니다.")

        String name,



        @NotBlank(message = "포지션은 필수입니다.")

        String position,



        @Past(message = "생년월일은 과거 날짜여야 합니다.")

        LocalDate birthDate,



        @NotNull(message = "등번호는 필수입니다.")

        @Min(value = 0, message = "등번호는 0 이상이어야 합니다.")

        @Max(value = 99, message = "등번호는 99 이하여야 합니다.")

        Integer backNumber,



        @NotNull(message = "구단 번호는 필수입니다.")

        Long teamId

) {

}