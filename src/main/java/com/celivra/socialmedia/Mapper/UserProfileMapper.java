package com.celivra.socialmedia.Mapper;

import com.celivra.socialmedia.Entity.UserProfile;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserProfileMapper {

    @Insert("INSERT INTO user_profile(id, nickname) VALUES(#{id}, #{nickname})")
    int createProfile(Integer id, String nickname);

    @Select("SELECT * FROM user_profile WHERE id = #{id}")
    UserProfile findById(Integer id);
}
