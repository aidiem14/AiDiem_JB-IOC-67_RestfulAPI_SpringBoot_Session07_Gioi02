package stringbootrestapi.recruitpro.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CandidateUpdateDTO {

    @NotBlank(message = "Address cannot be empty")
    private String address;

    @Size(min = 10, max = 200, message = "size must be between 10 and 200")
    private String bio;

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }
}
