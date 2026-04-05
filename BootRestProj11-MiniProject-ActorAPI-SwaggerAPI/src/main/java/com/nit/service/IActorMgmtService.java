//IActorMgmtService.java
package com.nit.service;

import com.nit.vo.ActorVO;

public interface IActorMgmtService {
	public String insertActor(ActorVO actor);
	public String insertActorsBatch(Iterable<ActorVO> actors);
	public Iterable<ActorVO> showAllActors();
	public ActorVO showActorById(int id);
	public Iterable<ActorVO> showActorByFeesRange(double startFee, double endFee);
	public String updateActor(ActorVO vo);
	public String updateActorFeeById(int id, double hikePercentage);
	public String deleteActorById(int id);
	public String deleteActorsByFeeRange(double start, double end);
}