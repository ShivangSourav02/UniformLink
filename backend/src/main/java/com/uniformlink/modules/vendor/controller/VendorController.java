package com.uniformlink.modules.vendor.controller;

import com.uniformlink.common.util.ApiResponse;
import com.uniformlink.modules.vendor.dto.VendorDTO;
import com.uniformlink.modules.vendor.entity.Vendor;
import com.uniformlink.modules.vendor.service.VendorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/vendors")
@RequiredArgsConstructor
@Tag(name = "Vendor Management", description = "Vendor Management APIs")
@SecurityRequirement(name = "bearer-jwt")
public class VendorController {

    private final VendorService vendorService;

    @GetMapping
    @Operation(summary = "Get all vendors", description = "Retrieve all vendors with pagination")
    public ResponseEntity<ApiResponse<Page<VendorDTO>>> getAllVendors(
            @PageableDefault(size = 20, page = 0, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        Page<VendorDTO> vendors = vendorService.getAllVendors(pageable);
        return ResponseEntity.ok(ApiResponse.success(vendors, "Vendors retrieved successfully"));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get vendor by ID", description = "Retrieve vendor details by ID")
    public ResponseEntity<ApiResponse<VendorDTO>> getVendorById(@PathVariable Long id) {
        VendorDTO vendor = vendorService.getVendorById(id);
        return ResponseEntity.ok(ApiResponse.success(vendor, "Vendor retrieved successfully"));
    }

    @GetMapping("/verified")
    @Operation(summary = "Get verified vendors", description = "Retrieve all verified vendors")
    public ResponseEntity<ApiResponse<Page<VendorDTO>>> getVerifiedVendors(
            @PageableDefault(size = 20, page = 0, sort = "averageRating", direction = Sort.Direction.DESC) Pageable pageable) {
        Page<VendorDTO> vendors = vendorService.getVerifiedVendors(pageable);
        return ResponseEntity.ok(ApiResponse.success(vendors, "Verified vendors retrieved successfully"));
    }

    @PostMapping
    @PreAuthorize("hasRole('VENDOR')")
    @Operation(summary = "Create vendor", description = "Create a new vendor profile")
    public ResponseEntity<ApiResponse<VendorDTO>> createVendor(@RequestBody VendorDTO vendorDTO) {
        VendorDTO createdVendor = vendorService.createVendor(vendorDTO);
        return new ResponseEntity<>(ApiResponse.success(createdVendor, "Vendor created successfully"), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('VENDOR')")
    @Operation(summary = "Update vendor", description = "Update vendor profile details")
    public ResponseEntity<ApiResponse<VendorDTO>> updateVendor(@PathVariable Long id, @RequestBody VendorDTO vendorDTO) {
        VendorDTO updatedVendor = vendorService.updateVendor(id, vendorDTO);
        return ResponseEntity.ok(ApiResponse.success(updatedVendor, "Vendor updated successfully"));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete vendor", description = "Delete vendor by ID")
    public ResponseEntity<ApiResponse<Void>> deleteVendor(@PathVariable Long id) {
        vendorService.deleteVendor(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Vendor deleted successfully"));
    }
}
