package ems.Dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.stereotype.Repository;

import ems.Set.DBConnectionInfo;
import ems.Set.EmsSet;

@Repository
public class EmsDao {
	private DBConnectionInfo dbInfo;

	public EmsDao(DBConnectionInfo dbInfo) {
		this.dbInfo = dbInfo;
	}
	
	private Connection getConnection() throws SQLException {
		return DriverManager.getConnection(dbInfo.getUrl(),dbInfo.getuId(),dbInfo.getuPw());
	}
	
	public void insert(EmsSet emsSet) {
		Connection conn;
		PreparedStatement pstmt;
		String sql = "Insert Into students(sNo, sName, sAge, sGender, sMajor) Values (?,?,?,?,?)";
		try {
			conn=getConnection();
			pstmt=conn.prepareStatement(sql);
			pstmt.setString(1, emsSet.getsNo());
			pstmt.setString(2, emsSet.getsName());
			pstmt.setInt(3, emsSet.getsAge());
			pstmt.setString(4, emsSet.getsGender());
			pstmt.setString(5, emsSet.getsMajor());
			pstmt.executeUpdate();
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
	}
	public void delete(EmsSet emsSet) {
		Connection conn;
		PreparedStatement pstmt;
		String sql="Delete from students where sNo = ?";
		try {
			conn=getConnection();
			pstmt=conn.prepareStatement(sql);
			pstmt.setString(1, emsSet.getsNo());
			pstmt.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	public EmsSet select(EmsSet emsSet) {
		Connection conn;
		PreparedStatement pstmt;
		String sql = "Select * from students where sNo = ?";
		ResultSet rs;
		try {
			conn=getConnection();
			pstmt=conn.prepareStatement(sql);
			pstmt.setString(1, emsSet.getsNo());
			rs=pstmt.executeQuery();
			if(rs.next()) {
				EmsSet es = new EmsSet();
				es.setsNo(rs.getString("sNo"));
				es.setsName(rs.getString("sName"));
				es.setsAge(rs.getInt("sAge"));
				es.setsGender(rs.getString("sGender"));
				es.setsMajor(rs.getString("sMajor"));
				return es;
			}else {
				return null;
			}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return null;
	}
	
	public void update(EmsSet emsSet) {
		Connection conn;
		PreparedStatement pstmt;
		String sql="Update students set sName=?, sAge=?, sGender=?, sMajor=? where sNo = ?";
		try {
			conn=getConnection();
			pstmt=conn.prepareStatement(sql);
			pstmt.setString(1, emsSet.getsName());
			pstmt.setInt(2, emsSet.getsAge());
			pstmt.setString(3, emsSet.getsGender());
			pstmt.setString(4, emsSet.getsMajor());
			pstmt.setString(5, emsSet.getsNo());
			pstmt.executeUpdate();
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	
}
