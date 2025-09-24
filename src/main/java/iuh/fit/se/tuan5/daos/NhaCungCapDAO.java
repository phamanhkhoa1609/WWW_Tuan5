package iuh.fit.se.tuan5.daos;

import iuh.fit.se.tuan5.models.NhaCungCap;

import java.util.List;

public interface NhaCungCapDAO {
    public List<NhaCungCap> findAll();
    public List<NhaCungCap> search(String kw);
}
