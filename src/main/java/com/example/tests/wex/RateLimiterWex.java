package com.example.tests.wex;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


/**
 * nubhav Agrawal
 * 12:39 PM
 * Design a rate limiter with a method allowRequest(String userId, long timestampInMilliseconds) that determines if a user's request is allowed based on a limit of N requests within a T milliseconds window.
 *
 * Provide an example demonstrating how your rate limiter handles allowed and rejected requests within a given time window and request count.
 *
 * Method:
 * boolean allowRequest(String userId, long timestampInMilliseconds)
 *
 *
 * This method determines whether a request is allowed.
 * userId: The ID of the requesting user.
 * timestampInMilliseconds: The current time of the request.
 *
 *
 * The method returns true if the request is permitted, and false otherwise.
 *
 *
 *
 *
 * Example Usage:
 *
 * Consider a rate limiter initialized with a maximum of N = 3 requests within a T = 100 milliseconds window.
 * Time 0: User "A" makes a request → Allowed.
 * Time 2: User "A" makes a request → Allowed.
 * Time 5: User "A" makes a request → Allowed.
 * Time 7: User "A" makes a request → Rejected (the limit of 3 requests within 100 milliseconds has been reached).
 * Time 11: User "A" makes a request → Allowed (the window has reset, as the last request was more than 100 milliseconds ago).
 * Expected Outputs: true, true, true, false, true.
 *
 *
 * Discussion:
 *
 *
 * 0          100|101----------200| --------- 300| ----- 400  |-----500 -- system time --|
 * |......0..** ....|3 --------- ..  |......N .***....|
 *
 * window  0 - 100
 *
 * re  = 10
 *
 * currentTime == 11
 *
 * 11/100= 0
 *
 * cT= 150000/100= 15000 window
 *
 * 15000 window count
 *
 *
 * start = 100*window number
 * end = 100*1window number +100
 *
 *
 *
 *
 * stae i
 *
 *
 *
 * system:
 * current window : |400- 500|
 *
 * request(U1, 100):
 * 	//stale request:
 *
 * 1. window is systme window
 *
 * 2. uuser request - time at which req was generated - might or might not fall in window
 *
 *
 * 3. current window has its own count: 0/ N
 *
 *
 *
 * 4. per user thing = N
 *
 *
 * 5. each window - multiple users -- iindivdual counts..
 *
 *
 *
 *
 * run this window --
 *
 * 100 sec -- needs tp check start /end of window ---
 *
 * ///
 *
 * User request
 *
 * class UserRequest{
 *
 * 	String userId;
 * 	Long reqTime;
 *
 * 	//getters setters
 * }
 *
 *
 * class Window{
 * 	int N;
 * 	//user -- N - window //
 *
 * 	for a window number --> user --> 3
 *
 * 	Map<Integer, Map<String, Integer> userWindowQouta;
 *
 *
 * 	int windowNumber;
 *
 *
 * 	// user 1 == 2 requesrs
 * 	// <u1, 2>
 *
 * 	long start; // check later
 * 	long windowSize;
 * 	long end; /// end = start+100;
 *
 * 	// getter setters
 * 	// one wondow rinning
 * 	// TODO: update window *staty, end and its counts
 *
 *
 * // 0-100 = 3
 *
 * //1
 *
 *
 * 	Integer getCurrentWindowQuota(String userId, long reqTime){
 *
 * 		Integer currentWindowNumber = this.windowNumber;
 *
 * 		// this mighe be old
 *
 * 		if(userWindowQouta.contaons(currentWind))
 * 		        {
 *
 *        }else{
 *
 * 			//clear the old data
 *        }
 *
 * 		Map<String, Integer> curreentWindowQuota = userWindowQouta.getOrdefault(currentWindowNumber, new HashMap());
 *
 *
 *
 * 		Intger currentUserREquests= curreentWindowQuota.getOrDefault(userId);
 *
 * 		return currentUserREquests;
 *
 *    * 	}
 *
 * 	Window(int n, long start, Map<String, Intger> userQuota, long windowSize){
 * 		this.N= n;
 * 		this.start- start;
 * 		this.end = start+ windowSize;
 * 		this.userQuota= userQuota;    * 	}
 *
 * 	long getCurrentStart(){
 * 		long currentTime = stem.currentMillisecond();
 *
 * 		long oldWindownumber = this.windNumber; //reset old data.
 *
 * 		this.windowNumber = currentTime/windowSize;
 *
 * 		long start = windowSize * windowNumber;
 *
 * 		return start;
 *    * 	}
 *
 * 	long getCurrentEnd(){
 *
 * 		long currentTime = stem.currentMillisecond();
 *
 * 		this.windowNumber = currentTime/windowSize;
 *
 * 		long end = windowSize* windownumber + windowSize;
 *
 * 		retuen end;
 *    * 	}
 *
 * 	public boolean IsValidRequestTime(String userID, ling reqrTime){
 *
 *
 * 		if(reqTime>=getCurrentStart() && reqTime <= getCurrentEnd()){
 * 			return true;
 *        }else{
 * 			return false;
 *        }
 *
 *
 *
 *    * 	}
 *
 * 	// logic -- we are coming after verfifying the current window
 * 	//window reset = all goes to 0
 *
 *
 * 	updateUserWindowQouta(userId, reqTime, count){
 *
 * 		userWindowQouta.getOrdefault(currentWindowNumber).put(userId, )
 *    * 	}
 *
 * 	public boolean ISValidRequestQuota(String userID, ling reqrTime){
 *
 * 		Intger currentCount = getCurrentWindowQuota(userId, reqTime);
 *
 *
 * 		if(currentCount == N){
 * 			return false;
 *        }
 *
 *
 * 		//consume it and updaye the count
 *
 * 		updateUserWindowQouta(userId, reqTime, currentCount+1);
 * 		return true;
 *
 * 		//TODO: makre sure > N
 *    * 	}
 *
 *
 *
 *
 * }
 *
 *
 * class RateLimter{
 *
 * 	// cuurent window -- defined
 * 	// window has multipel user requests- some sort of notion of N -- defined
 *
 *
 * 	// check thing current wondow --> user --> quota --> check
 *
 * 	..
 *    * 	@Autorired
 *    * 	Window window;
 *
 * 	boolean allowRequest(String userId, long timestampInMilliseconds){
 *
 * 		//1. is request valid wrt to current window
 *
 * 		if(!window.IsValidRequestTime(userId, timestampInMilliseconds)){
 *
 * 			return false;
 *
 *        }
 * 		//2. is request valid wrt to its quota
 *
 * 		if(!window.ISValidRequestQuota(userId, timestampInMilliseconds){
 *
 * 			return false;
 *
 *        }
 *
 * 		return true;
 *    * 	}
 *
 * }
 *
 *
 *
 * class Runner{
 * @AutoWrired
 * RateLimter limter;
 *
 *
 * 	psvm(){
 *
 *
 * 		Window window= new Wondow(3, system.currentMillisecons(), new HashMap(), 100);
 *
 *
 *
 * 		USerReq  ur= new UserRequest(1, 100);
 * 		Boolean isAccpted= limter.accept(ur, ur.reqTime);
 * 		sout(isAccepted);
 *    * 	}
 * }
 *
 *
 *
 *
 * ///
 */

@RestController
@RequestMapping("/rate-limiter")
@Slf4j
public class RateLimiterWex {

    final RateLimiterService rateLimiterService;

    public RateLimiterWex(RateLimiterService rateLimiterService) {
        this.rateLimiterService = rateLimiterService;
    }

    @PostMapping("/request")
    public boolean acceptRequest(@RequestBody  UserRequest userRequest){
        if(rateLimiterService.allowRequest(userRequest.getUserId(), System.currentTimeMillis())){
            log.info("successful request {}", userRequest);
            return true;
        }else{
            log.info("unsuccessful request {}", userRequest);
            return false;
        }
    }


}
