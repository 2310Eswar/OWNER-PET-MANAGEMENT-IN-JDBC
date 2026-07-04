package com.jdbc.repository.impl;


import com.jdbc.dto.OwnerDTO;
import com.jdbc.exception.InternalServiceException;
import com.jdbc.repository.OwnerRepository;
import com.jdbc.util.DBUtil;
import com.jdbc.util.MapperUtil;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class OwnerRepositoryImpl implements OwnerRepository {

    @Override
    public void saveOwner(OwnerDTO owner) {
        String sql ="INSERT INTO owner_table (id, first_name, last_name, gender, city, state, mobile_number, email_id, pet_id, pet_name, pet_date_of_birth, pet_gender, pet_type) values (?, ?, ?, ?, ?, ?, ?, ?, ?,?,?,?,?)";
        try(Connection con =DBUtil.getConnection();
        PreparedStatement preparedStatement= con.prepareStatement(sql)){
            preparedStatement.setInt(1,owner.getId());
            preparedStatement.setString(2,owner.getFirstName());
            preparedStatement.setString(3,owner.getLastName());
            preparedStatement.setString(4,owner.getGender().toString());
            preparedStatement.setString(5,owner.getCity());
            preparedStatement.setString(6,owner.getState());
            preparedStatement.setString(7,owner.getMobileNumber());
            preparedStatement.setString(8,owner.getEmailId());
            preparedStatement.setInt(9,owner.getPetId());
            preparedStatement.setString(10,owner.getPetName());
            preparedStatement.setDate(11, Date.valueOf(owner.getPetBirthDate()));
            preparedStatement.setString(12,owner.getPetGender().toString());
            preparedStatement.setString(13,owner.getPetType().toString());
            preparedStatement.executeUpdate();


        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

    @Override
    public OwnerDTO findOwner(int ownerId) {

        String sql = "Select * from owner_table where id=?";
        OwnerDTO ownerDto=null;
        try(Connection con = DBUtil.getConnection()){
            PreparedStatement preparedStatement=con.prepareStatement(sql);
            preparedStatement.setInt(1,ownerId);
            try (ResultSet rs =preparedStatement.executeQuery()){
                while (rs.next()){
                    ownerDto= MapperUtil.convertOwnerResultSetToDto(rs);

                }
            }

        } catch (Exception e) {
            throw new InternalServiceException(e.getMessage());
        }
        return ownerDto;
    }

    @Override
    public void updatePetDetails(int ownerId, String petName) {
        String sql="Update Owner_Table set pet_name=? where id=?";
        try (Connection con = DBUtil.getConnection();
        PreparedStatement ps= con.prepareStatement(sql)){
            ps.setString(1,petName);
            ps.setInt(2,ownerId);
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

    @Override
    public void deleteOwner(int ownerId) {
        String sql="Delete from owner_Table where id=?";
        try(Connection con = DBUtil.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1,ownerId);
            ps.executeUpdate();

        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    @Override
    public List<OwnerDTO> findAllOwners() {
        String sql= "Select * from Owner_Table";
        OwnerDTO ownerDTO=null;
        List<OwnerDTO> list=new ArrayList<>();
        try(Connection con= DBUtil.getConnection();
            Statement st= con.createStatement() ){
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()){
                ownerDTO=MapperUtil.convertOwnerResultSetToDto(rs);
                list.add(ownerDTO);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return list;
    }

    @Override
    public List<OwnerDTO> findOwner(String ownerEmailId, LocalDate petBirthDate) {
        String sql="Select * from Owner_Table where email_id=?and pet_date_of_birth=?";
        OwnerDTO ownerDTO=null;
        List<OwnerDTO> list=new ArrayList<>();
        try (Connection con =DBUtil.getConnection();
        PreparedStatement ps= con.prepareStatement(sql)){
            ps.setString(1,ownerEmailId);
            ps.setDate(2, Date.valueOf(petBirthDate));
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                ownerDTO=MapperUtil.convertOwnerResultSetToDto(rs);
                list.add(ownerDTO);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return list;
    }
}
