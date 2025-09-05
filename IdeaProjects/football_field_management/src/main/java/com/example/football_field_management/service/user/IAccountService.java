<<<<<<<< HEAD:src/main/java/com/example/football_field_management/service/Admin/users/IAccountService.java
package com.example.football_field_management.service.Admin.users;
========
package com.example.football_field_management.service.user;
>>>>>>>> 529b99f772a808895156397afae021dce41aec9c:src/main/java/com/example/football_field_management/service/user/IAccountService.java

import com.example.football_field_management.dto.AuthResponse;
import com.example.football_field_management.dto.LoginRequest;
import com.example.football_field_management.model.Account;
import com.example.football_field_management.service.IGeneraService;
<<<<<<<< HEAD:src/main/java/com/example/football_field_management/service/Admin/users/IAccountService.java
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
========
>>>>>>>> 529b99f772a808895156397afae021dce41aec9c:src/main/java/com/example/football_field_management/service/user/IAccountService.java

public interface IAccountService extends IGeneraService<Account> {
    AuthResponse login(LoginRequest loginRequest);
    Page<Account> getAccountsPaginated(Pageable pageable);

    Page<Account> searchAccounts(String keyword, Pageable pageable);


}
