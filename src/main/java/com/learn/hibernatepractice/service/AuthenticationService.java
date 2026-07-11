package com.learn.hibernatepractice.service;

import com.learn.hibernatepractice.dto.LoginRequest;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final AuthenticationManager authenticationManager;
    private final SecurityContextRepository securityContextRepository;


    public Authentication authenticate(LoginRequest request ,
                                       HttpServletRequest httpServletRequest,
                                       HttpServletResponse httpServletResponse

    ) {

        Authentication authentication = authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(request.getUsername(),
                                request.getPassword()
                        ));

        SecurityContext context = SecurityContextHolder.createEmptyContext();
        //this tells for this request this is the logged in user
        context.setAuthentication(authentication);
        //here ,first spring will create session object and store the securitycontext to it
        //and along with response cokkie is sent which will contain the jsessionId
        //next request use the JsessionId to get the session object and Authenticaion obj
        securityContextRepository.saveContext(context, httpServletRequest, httpServletResponse );


        //when this request finishes the threadlocal will be cleared that's why securityContextRepository
        return authentication;
    }

}
