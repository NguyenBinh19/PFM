package vn.edu.fpt.pfm.retrofit;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;
import vn.edu.fpt.pfm.dto.ApiResponse;
import vn.edu.fpt.pfm.dto.auth.AuthenticationRequest;
import vn.edu.fpt.pfm.dto.auth.AuthenticationResponse;
import vn.edu.fpt.pfm.model.User;

public interface UserApi {
    @POST("/pfm/users")
    Call<ApiResponse<User>> save(@Body User user);
    @POST("/pfm/auth/token")
    Call<ApiResponse<AuthenticationResponse>> login(@Body AuthenticationRequest request);

}