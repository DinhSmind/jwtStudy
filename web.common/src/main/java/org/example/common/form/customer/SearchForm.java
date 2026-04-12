package org.example.common.form.customer;

import lombok.Data;

import java.util.List;
import java.util.Optional;

@Data
public class SearchForm {
    private String name;
    private Integer age;
    private List<String> genders;


    public boolean isChecked(String gender){
        return Optional.ofNullable(getGenders())
                .map(genders -> genders.contains(gender))
                .orElse(false)
                ;
    }
}
