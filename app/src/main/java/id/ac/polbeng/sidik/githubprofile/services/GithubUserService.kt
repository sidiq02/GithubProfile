package id.ac.polbeng.sidik.githubprofile.services

import id.ac.polbeng.sidik.githubprofile.models.GithubUser
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Header

interface GithubUserService {
    @GET("users/{login}")
    fun loginUser(
        @Header("Authorization") token: String,
        @Path("login") userLogin: String
    ): Call<GithubUser>

    fun loginUser(string: kotlin.String): retrofit2.Call<id.ac.polbeng.sidik.githubprofile.models.GithubUser>
}