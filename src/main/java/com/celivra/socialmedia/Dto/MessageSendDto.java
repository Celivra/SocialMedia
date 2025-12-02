package com.celivra.socialmedia.Dto;

import lombok.Data;

@Data
public class MessageSendDto {
    Integer receiverId;
    String content;
}
