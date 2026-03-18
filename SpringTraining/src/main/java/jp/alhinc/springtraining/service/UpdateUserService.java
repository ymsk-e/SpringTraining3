package jp.alhinc.springtraining.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import jp.alhinc.springtraining.entity.User;
import jp.alhinc.springtraining.form.EditUserForm;
import jp.alhinc.springtraining.mapper.UserMapper;

@Service
public class UpdateUserService {

    @Autowired
    private UserMapper mapper;

    public EditUserForm getForm(Long id) {
        User user = mapper.findById(id);
        if (user == null) {
            // 404 を返す
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "ユーザーが存在しません");
        }
        EditUserForm form = new EditUserForm();
        form.setId(user.getId());
        form.setLoginId(user.getLoginId());
        form.setName(user.getName());
        form.setBranchId(user.getBranchId());
        form.setDepartmentId(user.getDepartmentId());
        return form;
    }

    @Transactional
    public void update(EditUserForm form) {
        User user = mapper.findById(form.getId());
        if (user == null) {
            // 404 を返す
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "ユーザーが存在しません");
        }

        user.setLoginId(form.getLoginId());
        user.setName(form.getName());
        user.setBranchId(form.getBranchId());
        user.setDepartmentId(form.getDepartmentId());

        if (form.getPassword() != null && !form.getPassword().isEmpty()) {
            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
            user.setPassword(encoder.encode(form.getPassword()));
        }

        mapper.update(user);
    }

    @Transactional
    public void stopUser(Long id) {
        User user = mapper.findById(id);
        if (user != null) {
            user.setActive(false);
            mapper.update(user);
        }
    }

    @Transactional
    public void activateUser(Long id) {
        User user = mapper.findById(id);
        if (user != null) {
            user.setActive(true);
            mapper.update(user);
        }
    }
}