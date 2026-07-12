package com.learn.hibernatepractice.util;


import com.learn.hibernatepractice.entity.Permission;
import com.learn.hibernatepractice.entity.Role;
import com.learn.hibernatepractice.entity.User;
import com.learn.hibernatepractice.repository.PermissionRepository;
import com.learn.hibernatepractice.repository.RoleRepository;
import com.learn.hibernatepractice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {

        // Prevent duplicate inserts
        if (userRepository.count() > 0) {
            return;
        }

        System.out.println("========== Seeding Security Data ==========");

        /*
         * ----------------------------------------------------
         * STEP 1 : Create Permissions
         * ----------------------------------------------------
         */

        Permission readStudent = permissionRepository.save(
                Permission.builder().name("READ_STUDENT").build());

        Permission createStudent = permissionRepository.save(
                Permission.builder().name("CREATE_STUDENT").build());

        Permission updateStudent = permissionRepository.save(
                Permission.builder().name("UPDATE_STUDENT").build());

        Permission deleteStudent = permissionRepository.save(
                Permission.builder().name("DELETE_STUDENT").build());

        Permission readDepartment = permissionRepository.save(
                Permission.builder().name("READ_DEPARTMENT").build());

        Permission createDepartment = permissionRepository.save(
                Permission.builder().name("CREATE_DEPARTMENT").build());

        Permission updateDepartment = permissionRepository.save(
                Permission.builder().name("UPDATE_DEPARTMENT").build());

        Permission deleteDepartment = permissionRepository.save(
                Permission.builder().name("DELETE_DEPARTMENT").build());


        /*
         * ----------------------------------------------------
         * STEP 2 : Create Roles
         * ----------------------------------------------------
         */

        Role adminRole = Role.builder()
                .name("ADMIN")
                .build();

        adminRole.getPermissions().addAll(Set.of(
                readStudent,
                createStudent,
                updateStudent,
                deleteStudent,
                readDepartment,
                createDepartment,
                updateDepartment,
                deleteDepartment
        ));

        roleRepository.save(adminRole);


        Role managerRole = Role.builder()
                .name("MANAGER")
                .build();

        managerRole.getPermissions().addAll(Set.of(
                readStudent,
                updateStudent,
                readDepartment
        ));

        roleRepository.save(managerRole);


        Role userRole = Role.builder()
                .name("USER")
                .build();

        userRole.getPermissions().addAll(Set.of(
                readStudent,
                readDepartment
        ));

        roleRepository.save(userRole);


        /*
         * ----------------------------------------------------
         * STEP 3 : Create Users
         * ----------------------------------------------------
         */

        User admin = User.builder()
                .username("admin")
                .email("admin@test.com")
                .password(passwordEncoder.encode("admin123"))
                .enabled(true)
                .accountLocked(false)
                .accountExpired(false)
                .credentialsExpired(false)
                .build();

        admin.getRoles().add(adminRole);


        User manager = User.builder()
                .username("manager")
                .email("manager@test.com")
                .password(passwordEncoder.encode("manager123"))
                .enabled(true)
                .accountLocked(false)
                .accountExpired(false)
                .credentialsExpired(false)
                .build();

        manager.getRoles().add(managerRole);


        User john = User.builder()
                .username("john")
                .email("john@test.com")
                .password(passwordEncoder.encode("password"))
                .enabled(true)
                .accountLocked(false)
                .accountExpired(false)
                .credentialsExpired(false)
                .build();

        john.getRoles().add(userRole);


        /*
         * ----------------------------------------------------
         * STEP 4 : Save Users
         * ----------------------------------------------------
         */

        userRepository.save(admin);
        userRepository.save(manager);
        userRepository.save(john);

        System.out.println("========== Security Data Seeded Successfully ==========");
    }
}
