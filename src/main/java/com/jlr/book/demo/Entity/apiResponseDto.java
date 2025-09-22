package com.jlr.book.demo.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class apiResponseDto<P> {

    private String Status;
    private String message;
    private P body;
}