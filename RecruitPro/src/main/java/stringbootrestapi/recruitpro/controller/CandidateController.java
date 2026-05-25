package stringbootrestapi.recruitpro.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import stringbootrestapi.recruitpro.model.dto.request.CandidateCreateDTO;
import stringbootrestapi.recruitpro.model.dto.request.CandidateUpdateDTO;
import stringbootrestapi.recruitpro.model.dto.response.ApiResponse;
import stringbootrestapi.recruitpro.model.dto.response.CandidateResponseDTO;
import stringbootrestapi.recruitpro.service.CandidateService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/candidates")
public class CandidateController {
    private final CandidateService candidateService;

    public CandidateController(CandidateService candidateService) {
        this.candidateService = candidateService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<CandidateResponseDTO>> createCandidate(@Valid @RequestBody CandidateCreateDTO candidateCreateDTO) {
        CandidateResponseDTO result = candidateService.saveCandidate(candidateCreateDTO);

        ApiResponse<CandidateResponseDTO> response = new ApiResponse<>(
                "201 CREATED",
                "Thêm mới ứng viên thành công!",
                result
        );

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<CandidateResponseDTO> updateCandidate(
            @PathVariable Long id,
            @Valid @ModelAttribute CandidateUpdateDTO candidateUpdateDTO) {

        CandidateResponseDTO result = candidateService.updateCandidate(id, candidateUpdateDTO);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }
}
