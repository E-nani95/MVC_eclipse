package ems.Service;

import org.springframework.stereotype.Service;

import ems.Dao.EmsDao;
import ems.Set.EmsSet;

@Service
public class EmsService {
	private EmsDao emsDao;

	public EmsService(EmsDao emsDao) {
		this.emsDao = emsDao;
	}
	
	public void insert(EmsSet emsSet) {
		emsDao.insert(emsSet);
	}
	
	public void delete(EmsSet emsSet) {
		emsDao.delete(emsSet);
	}
	
	public EmsSet select(EmsSet emsSet) {
		return emsDao.select(emsSet);
	}
	
	public void update(EmsSet emsSet) {
		emsDao.update(emsSet);
	}

	

}
