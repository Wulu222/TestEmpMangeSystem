package com.wangdapao.test;

import com.wangdapao.dao.EmpDao;
import com.wangdapao.po.Card;
import com.wangdapao.po.Employee;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.junit.Before;
import org.junit.Test;

import java.io.IOException;
import java.io.InputStream;

public class TestEmpManager {

    SqlSessionFactory sqlSessionFactory;

    @Before
    public void init() throws Exception {
        InputStream inputStream = Resources.getResourceAsStream("mybatis-config.xml");
        sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
    }

    @Test
    public void testGetEmpByIdDao(){
        SqlSession getEmpById = sqlSessionFactory.openSession();
        EmpDao mapper = getEmpById.getMapper(EmpDao.class);
        Employee employee = mapper.getEmpById(1);
        System.out.println(employee);
        getEmpById.commit();
        getEmpById.close();
    }

    @Test
    public void insertEmpDao(){
        SqlSession insertEmp = sqlSessionFactory.openSession();
        EmpDao mapper = insertEmp.getMapper(EmpDao.class);
        Employee employee = new Employee(4, "王大炮", 22, "boss",4);
        int insert = mapper.insertEmp(employee);
        System.out.println(insert);
        insertEmp.commit();
        insertEmp.close();
    }

    @Test
    public void updateEmpDao(){
        SqlSession updateEmp = sqlSessionFactory.openSession();
        EmpDao mapper = updateEmp.getMapper(EmpDao.class);
        Employee employee = new Employee(4, "张大", 22, "boss",4);
        int update = mapper.updateEmp(employee);
        System.out.println(update);
        updateEmp.commit();
        updateEmp.close();
    }

    @Test
    public void deleteEmp(){
        SqlSession deleteEmp = sqlSessionFactory.openSession();
        int i = deleteEmp.getMapper(EmpDao.class).deleteEmp(4);
        System.out.println(1);
        deleteEmp.commit();
        deleteEmp.close();
    }

    @Test
    public void testOneByOne(){

        SqlSession oneByOne = sqlSessionFactory.openSession();
        Employee employee = oneByOne.getMapper(EmpDao.class).getEmpInfoAndCardInfo(1);
        System.out.println(employee);
        oneByOne.commit();
        oneByOne.close();
    }
}
