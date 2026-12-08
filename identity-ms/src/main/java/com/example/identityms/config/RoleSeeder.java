package com.example.identityms.config;

import com.example.identityms.model.Role;
import com.example.identityms.model.enums.UserRole;
import com.example.identityms.repo.RoleRepo;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Configuration
@RequiredArgsConstructor
public class RoleSeeder implements ApplicationRunner {
    private final RoleRepo roleRepo;
    private static final Logger LOG = LoggerFactory.getLogger(RoleSeeder.class);
    @Override
    public void run(ApplicationArguments args) throws Exception {
        if(args.getOptionValues("seeder") != null){
            List<String> seeder = Arrays.asList(args.getOptionValues("seeder").get(0).split(","));
            runSeeder();
            if(seeder.contains("role")) {
                LOG.info("Success run role seeder");

            }
        } else {
            LOG.info("Seeder skipped !");
        }
    }

    public void runSeeder() {
        List<Role> roles = new ArrayList<Role>();
        roles.add(Role.builder().name(UserRole.USER).description("Customer").build());
        roles.add(Role.builder().name(UserRole.ADMIN).description("Admin").build());
        roles.add(Role.builder().name(UserRole.SELLER).description("Seller and Inventory").build());
        for (Role role : roles) {
            roleRepo.save(role);
            LOG.info("Success run role seeder {}",role.getName());

        }
    }
}
