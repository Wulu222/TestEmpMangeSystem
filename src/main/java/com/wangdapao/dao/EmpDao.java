package com.wangdapao.dao;

import com.wangdapao.po.Employee;

public interface EmpDao {

    public Employee getEmpById(int id);
    public int insertEmp(Employee employee);
    public int updateEmp(Employee employee);
    public int deleteEmp(int id);

    public Employee getEmpInfoAndCardInfo(int id);
}
