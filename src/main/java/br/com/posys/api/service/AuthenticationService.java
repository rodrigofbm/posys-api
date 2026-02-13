package br.com.posys.api.service;

import br.com.posys.api.application.input.auth.AuthRequest;
import br.com.posys.api.application.input.cellphone.CellPhoneRequest;
import br.com.posys.api.application.input.user.UserCreateRequest;
import br.com.posys.api.domain.model.*;

import br.com.posys.api.service.utils.StringUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;

@Service
public class AuthenticationService {

    private final AuthenticationManager authenticationManager;
    private final UserService userService;

    public AuthenticationService(AuthenticationManager authenticationManager, UserService userService) {
        this.authenticationManager = authenticationManager;
        this.userService = userService;
    }

    public Authentication auth(AuthRequest body) {
        var usernamePassword = new UsernamePasswordAuthenticationToken(body.getEmail(), body.getPassword());
        return authenticationManager.authenticate(usernamePassword);
    }

    @Transactional
    public User register(UserCreateRequest body) {
        var entity = new User();
        var cellphone = new CellPhone();
        var address = new Address();
        var city = new City();

        cellphone.setPrefix(body.getCellPhone().getPrefix());
        cellphone.setNumber(body.getCellPhone().getNumber());
        cellphone.setDdd(body.getCellPhone().getDdd());

        city.setId(body.getAddress().getCityId());

        address.setZipcode(body.getAddress().getZipcode());
        address.setCity(city);
        address.setComplement(body.getAddress().getComplement());
        address.setNumber(body.getAddress().getNumber());
        address.setNeighborhood(body.getAddress().getNeighborhood());
        address.setStreet(body.getAddress().getStreet());

        entity.setActive(true);
        entity.setCreatedAt(OffsetDateTime.now());
        entity.setCellPhone(cellphone);
        entity.setEmail(body.getEmail());
        entity.setName(body.getName());
        entity.setCpf(body.getCpf());
        entity.setAddress(address);

        if(body.getPassword() == null || body.getPassword().isBlank() || body.getPassword().isEmpty()) {
            var randPassword = StringUtil.generateRandomString(10);
            body.setPassword(randPassword);
        }

        var hashedPassword = new BCryptPasswordEncoder().encode(body.getPassword());
        entity.setPassword(hashedPassword);

        return userService.save(entity);
    }

    public User findByCellPhone(CellPhoneRequest request) {
        var cellphone = new CellPhone();
        cellphone.setPrefix(request.getPrefix());
        cellphone.setDdd(request.getDdd());
        cellphone.setNumber(request.getNumber());
        return userService.findByCellPhone(cellphone);
    }
}
