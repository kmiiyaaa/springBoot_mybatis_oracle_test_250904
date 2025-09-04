package com.kmii.member.dao;

import java.util.List;

import com.kmii.member.dto.MemberDto;

public interface MemberDao {
	
	public void joinMemberDao(String memeberid, String memberpw, String membername);
	
	public List<MemberDto> listMemberDao();
	
	public void deleteMemberDao(String memberid);

}
