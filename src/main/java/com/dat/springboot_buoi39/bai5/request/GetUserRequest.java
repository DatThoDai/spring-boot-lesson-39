package com.dat.springboot_buoi39.bai5.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GetUserRequest {
    private int page;
    private int size;
}
