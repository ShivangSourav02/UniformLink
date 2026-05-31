package com.uniformlink.modules.school.controller;

import com.uniformlink.common.util.ApiResponse;
import com.uniformlink.modules.school.dto.SchoolDTO;
import com.uniformlink.modules.school.entity.School;
import com.uniformlink.modules.school.service.SchoolService;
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
@RequestMapping("/api/schools")
@RequiredArgsConstructor
@Tag(name = "School Management", description = "School Management APIs")
@SecurityRequirement(name = "bearer-jwt")
public class SchoolController {

    private final SchoolService schoolService;

    @GetMapping
    @Operation(summary = "Get all schools", description = "Retrieve all schools with pagination")
    public ResponseEntity<ApiResponse<Page<SchoolDTO>>> getAllSchools(
            @PageableDefault(size = 20, page = 0, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        Page<SchoolDTO> schools = schoolService.getAllSchools(pageable);
        return ResponseEntity.ok(ApiResponse.success(schools, "Schools retrieved successfully"));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get school by ID", description = "Retrieve school details by ID")
    public ResponseEntity<ApiResponse<SchoolDTO>> getSchoolById(@PathVariable Long id) {
        SchoolDTO school = schoolService.getSchoolById(id);
        return ResponseEntity.ok(ApiResponse.success(school, "School retrieved successfully"));
    }

    @PostMapping
    @PreAuthorize("hasRole('SCHOOL')")
    @Operation(summary = "Create school", description = "Create a new school profile")
    public ResponseEntity<ApiResponse<SchoolDTO>> createSchool(@RequestBody SchoolDTO schoolDTO) {
        SchoolDTO createdSchool = schoolService.createSchool(schoolDTO);
        return new ResponseEntity<>(ApiResponse.success(createdSchool, "School created successfully"), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('SCHOOL')")
    @Operation(summary = "Update school", description = "Update school profile details")
    public ResponseEntity<ApiResponse<SchoolDTO>> updateSchool(@PathVariable Long id, @RequestBody SchoolDTO schoolDTO) {
        SchoolDTO updatedSchool = schoolService.updateSchool(id, schoolDTO);
        return ResponseEntity.ok(ApiResponse.success(updatedSchool, "School updated successfully"));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete school", description = "Delete school by ID")
    public ResponseEntity<ApiResponse<Void>> deleteSchool(@PathVariable Long id) {
        schoolService.deleteSchool(id);
        return ResponseEntity.ok(ApiResponse.success(null, "School deleted successfully"));
    }
}
