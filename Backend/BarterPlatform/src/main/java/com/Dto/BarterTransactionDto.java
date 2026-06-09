package com.BarterPlatform.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BarterTransactionDto {

	private Long buyerId;
    private Long providerId;
    private Long listingId;
    private Integer credits;
	
}
