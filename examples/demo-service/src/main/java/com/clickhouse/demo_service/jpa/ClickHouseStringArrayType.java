package com.clickhouse.demo_service.jpa;

import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.usertype.UserType;
import java.io.Serializable;
import java.sql.*;
import java.util.*;

public class ClickHouseStringArrayType implements UserType<Collection> {

    @Override
    public int getSqlType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Class<Collection> returnedClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Collection x, Collection y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode(Collection x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Collection nullSafeGet(ResultSet rs, int position, SharedSessionContractImplementor session, Object owner) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void nullSafeSet(PreparedStatement st, Collection value, int index, SharedSessionContractImplementor session) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Collection deepCopy(Collection value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isMutable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Serializable disassemble(Collection value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Collection assemble(Serializable cached, Object owner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
