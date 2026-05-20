package service;

import entity.Profile;
import repository.ProfileRepo;

import java.util.Optional;

public class ProfileService {
    private final ProfileRepo profileRepo = new ProfileRepo();

    public Profile getUserById(Long id) {
        Optional<Profile> optional = profileRepo.getProfileById(id);
        return optional.orElse(null);
    }
}
