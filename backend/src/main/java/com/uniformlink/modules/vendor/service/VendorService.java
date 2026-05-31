package com.uniformlink.modules.vendor.service;

import com.uniformlink.common.exception.ResourceNotFoundException;
import com.uniformlink.modules.vendor.dto.VendorDTO;
import com.uniformlink.modules.vendor.entity.Vendor;
import com.uniformlink.modules.vendor.repository.VendorRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class VendorService {

    private final VendorRepository vendorRepository;

    @Transactional
    public VendorDTO createVendor(VendorDTO vendorDTO) {
        Vendor vendor = mapToEntity(vendorDTO);
        Vendor savedVendor = vendorRepository.save(vendor);
        log.info("Vendor created successfully with ID: {}", savedVendor.getId());
        return mapToDTO(savedVendor);
    }

    public VendorDTO getVendorById(Long id) {
        Vendor vendor = vendorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vendor", "id", id));
        return mapToDTO(vendor);
    }

    public VendorDTO getVendorByUserId(Long userId) {
        Vendor vendor = vendorRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Vendor", "userId", userId));
        return mapToDTO(vendor);
    }

    public Page<VendorDTO> getAllVendors(Pageable pageable) {
        return vendorRepository.findAll(pageable)
                .map(this::mapToDTO);
    }

    public Page<VendorDTO> getVendorsByStatus(Vendor.VendorStatus status, Pageable pageable) {
        return vendorRepository.findByStatus(status, pageable)
                .map(this::mapToDTO);
    }

    public Page<VendorDTO> getVerifiedVendors(Pageable pageable) {
        return vendorRepository.findByVerificationStatus(Vendor.VerificationStatus.VERIFIED, pageable)
                .map(this::mapToDTO);
    }

    @Transactional
    public VendorDTO updateVendor(Long id, VendorDTO vendorDTO) {
        Vendor vendor = vendorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vendor", "id", id));

        updateVendorFields(vendor, vendorDTO);
        Vendor updatedVendor = vendorRepository.save(vendor);
        log.info("Vendor updated successfully with ID: {}", updatedVendor.getId());
        return mapToDTO(updatedVendor);
    }

    @Transactional
    public void deleteVendor(Long id) {
        Vendor vendor = vendorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vendor", "id", id));
        vendorRepository.delete(vendor);
        log.info("Vendor deleted successfully with ID: {}", id);
    }

    private void updateVendorFields(Vendor vendor, VendorDTO dto) {
        if (dto.getCompanyName() != null) vendor.setCompanyName(dto.getCompanyName());
        if (dto.getAddress() != null) vendor.setAddress(dto.getAddress());
        if (dto.getCity() != null) vendor.setCity(dto.getCity());
        if (dto.getState() != null) vendor.setState(dto.getState());
        if (dto.getCountry() != null) vendor.setCountry(dto.getCountry());
        if (dto.getPhoneNumber() != null) vendor.setPhoneNumber(dto.getPhoneNumber());
        if (dto.getWebsite() != null) vendor.setWebsite(dto.getWebsite());
        if (dto.getContactPersonName() != null) vendor.setContactPersonName(dto.getContactPersonName());
        if (dto.getContactPersonEmail() != null) vendor.setContactPersonEmail(dto.getContactPersonEmail());
        if (dto.getLogoUrl() != null) vendor.setLogoUrl(dto.getLogoUrl());
        if (dto.getStatus() != null) vendor.setStatus(dto.getStatus());
    }

    private VendorDTO mapToDTO(Vendor vendor) {
        return VendorDTO.builder()
                .id(vendor.getId())
                .userId(vendor.getUserId())
                .companyName(vendor.getCompanyName())
                .registrationNumber(vendor.getRegistrationNumber())
                .taxId(vendor.getTaxId())
                .address(vendor.getAddress())
                .city(vendor.getCity())
                .state(vendor.getState())
                .postalCode(vendor.getPostalCode())
                .country(vendor.getCountry())
                .phoneNumber(vendor.getPhoneNumber())
                .website(vendor.getWebsite())
                .contactPersonName(vendor.getContactPersonName())
                .contactPersonEmail(vendor.getContactPersonEmail())
                .businessType(vendor.getBusinessType())
                .yearsInBusiness(vendor.getYearsInBusiness())
                .logoUrl(vendor.getLogoUrl())
                .certificateUrl(vendor.getCertificateUrl())
                .averageRating(vendor.getAverageRating())
                .totalReviews(vendor.getTotalReviews())
                .status(vendor.getStatus())
                .verificationStatus(vendor.getVerificationStatus())
                .createdAt(vendor.getCreatedAt())
                .updatedAt(vendor.getUpdatedAt())
                .build();
    }

    private Vendor mapToEntity(VendorDTO dto) {
        return Vendor.builder()
                .userId(dto.getUserId())
                .companyName(dto.getCompanyName())
                .registrationNumber(dto.getRegistrationNumber())
                .taxId(dto.getTaxId())
                .address(dto.getAddress())
                .city(dto.getCity())
                .state(dto.getState())
                .postalCode(dto.getPostalCode())
                .country(dto.getCountry())
                .phoneNumber(dto.getPhoneNumber())
                .website(dto.getWebsite())
                .contactPersonName(dto.getContactPersonName())
                .contactPersonEmail(dto.getContactPersonEmail())
                .businessType(dto.getBusinessType())
                .yearsInBusiness(dto.getYearsInBusiness())
                .logoUrl(dto.getLogoUrl())
                .certificateUrl(dto.getCertificateUrl())
                .status(dto.getStatus())
                .verificationStatus(dto.getVerificationStatus())
                .build();
    }
}
