/*
 * Brief: Contact information holder for domain models (email, phone, emergency contact).
 */
package com.muhikira.mapstruct.hrms.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContactInfo {
    private String email;
    private String phone;
    private String emergencyContact;
}
