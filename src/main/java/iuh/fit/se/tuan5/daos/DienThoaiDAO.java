package iuh.fit.se.tuan5.daos;

import iuh.fit.se.tuan5.models.DienThoai;

import java.util.List;

public interface DienThoaiDAO {
    public List<DienThoai> getByNcc(String ncc);
    public List<DienThoai> findAll();
    public DienThoai add(DienThoai dt);
    public void delete(String ma);
    public DienThoai update(DienThoai dt);
}
