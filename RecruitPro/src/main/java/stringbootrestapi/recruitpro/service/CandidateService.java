package stringbootrestapi.recruitpro.service;

import stringbootrestapi.recruitpro.model.dto.request.CandidateCreateDTO;
import stringbootrestapi.recruitpro.model.dto.request.CandidateUpdateDTO;
import stringbootrestapi.recruitpro.model.dto.response.CandidateResponseDTO;

public interface CandidateService {
    CandidateResponseDTO saveCandidate(CandidateCreateDTO candidateCreateDTO);
    CandidateResponseDTO updateCandidate(Long id, CandidateUpdateDTO dto);
}
