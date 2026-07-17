package org.techhub.service;

import java.util.List;

import org.techhub.model.JcbModel;

public interface JcbService {
  public  boolean saveJcb(JcbModel model);
  public  List<JcbModel> getAllJcb();  
  public  JcbModel updateJcb(JcbModel model);
  public boolean deleteJcb(int jcbId);
}



