package org.techhub.service;

import java.util.List;

import org.techhub.model.JcbModel;
import org.techhub.repositery.JcbRepositery;
import org.techhub.repositery.JcbRepositeryImpl;

public class JcbServiceImpl implements JcbService {

	private JcbRepositery jcbrepo = new JcbRepositeryImpl();

	@Override
	public boolean saveJcb(JcbModel model) {
		boolean b = jcbrepo.saveJcb(model);
		return b;
		// TODO Auto-generated method stub

	} 

	@Override
	public List<JcbModel> getAllJcb() {
		// TODO Auto-generated method stub
		return jcbrepo.getAllJcb();
	}

	@Override
	public JcbModel updateJcb(JcbModel model) {
		// TODO Auto-generated method stub
		return jcbrepo.updateJcb(model);
	}

	@Override
	public boolean deleteJcb(int jcbId) {
		// TODO Auto-generated method stub
		return jcbrepo.deleteJcb(jcbId);
	}

}
