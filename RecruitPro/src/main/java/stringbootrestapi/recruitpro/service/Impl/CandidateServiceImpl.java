package stringbootrestapi.recruitpro.service.Impl;

import org.springframework.stereotype.Service;
import stringbootrestapi.recruitpro.model.dto.request.CandidateCreateDTO;
import stringbootrestapi.recruitpro.model.dto.request.CandidateUpdateDTO;
import stringbootrestapi.recruitpro.model.dto.response.CandidateResponseDTO;
import stringbootrestapi.recruitpro.model.entity.Candidate;
import stringbootrestapi.recruitpro.repository.CandidateRepository;
import stringbootrestapi.recruitpro.service.CandidateService;

@Service
public class CandidateServiceImpl implements CandidateService {

    private final CandidateRepository candidateRepository;

    public CandidateServiceImpl(CandidateRepository candidateRepository) {
        this.candidateRepository = candidateRepository;
    }

    @Override
    public CandidateResponseDTO saveCandidate(CandidateCreateDTO dto) {
        Candidate candidate = new Candidate();
        candidate.setFullName(dto.getFullName());
        candidate.setEmail(dto.getEmail());
        candidate.setAge(dto.getAge());
        candidate.setYearsOfExperience(dto.getYearsOfExperience());
        candidate.setPhoneNumber(dto.getPhoneNumber());

        Candidate savedCandidate = candidateRepository.save(candidate);

        CandidateResponseDTO responseDTO = new CandidateResponseDTO();
        responseDTO.setId(savedCandidate.getId());
        responseDTO.setFullName(savedCandidate.getFullName());
        responseDTO.setEmail(savedCandidate.getEmail());
        responseDTO.setAge(savedCandidate.getAge());
        responseDTO.setYearsOfExperience(savedCandidate.getYearsOfExperience());
        responseDTO.setPhoneNumber(savedCandidate.getPhoneNumber());

        return responseDTO;
    }

    @Override
    public CandidateResponseDTO updateCandidate(Long id, CandidateUpdateDTO dto) {
        Candidate candidate = candidateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Candidate not found"));

        candidate.setAddress(dto.getAddress());
        candidate.setBio(dto.getBio());

        Candidate updatedCandidate = candidateRepository.save(candidate);

        CandidateResponseDTO response = new CandidateResponseDTO();
        response.setId(updatedCandidate.getId());
        response.setFullName(updatedCandidate.getFullName());
        response.setEmail(updatedCandidate.getEmail());
        response.setAge(updatedCandidate.getAge());
        response.setYearsOfExperience(updatedCandidate.getYearsOfExperience());
        response.setAddress(updatedCandidate.getAddress());
        response.setBio(updatedCandidate.getBio());

        return response;
    }
}
