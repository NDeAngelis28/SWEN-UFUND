package com.ufund.api.ufundapi.persistence;

import java.io.IOException;

import com.ufund.api.ufundapi.Model.Need;

public class CupboardFileDAO implements CupboardDAO {

    @Override
    public Need[] getNeeds() throws IOException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getNeeds'");
    }

    @Override
    public Need[] findNeeds(String containsText) throws IOException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findNeeds'");
    }

    @Override
    public Need getNeed(String name) throws IOException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getNeed'");
    }

    @Override
    public Need createNeed(Need need) throws IOException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'createNeed'");
    }

    @Override
    public Need updateNeed(Need need) throws IOException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateNeed'");
    }

    @Override
    public boolean deleteNeed(String name) throws IOException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteNeed'");
    }

}
