package com.todo.Controller;

import java.util.List;

import org.springframework.beans.BeanUtils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.todo.Binding.Logindto;
import com.todo.Binding.user;
import com.todo.Entity.userEntity;
import com.todo.Repository.UserRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/task")
public class UserController {
	
	@Autowired
	UserRepository userRepository;
	
	@GetMapping("")
	public String userRegister(Model model)
	{
		model.addAttribute("user",new user());
		return "register";
	}
	
	@PostMapping("/register")
	public String saveData(Model model,@ModelAttribute("user")user user)
	{
		userEntity entity=new userEntity();
		BeanUtils.copyProperties(user,entity);
		userEntity save = userRepository.save(entity);
		if(save!=null)
		{
			model.addAttribute("msg","data saved");
			model.addAttribute("user1",new Logindto());
			return "login";
		}
		else
		{
			model.addAttribute("msg","data not saved");
			model.addAttribute("user", new user());
			return "register";
		}
	}
	
	@PostMapping("/login")
	public String loginpage(Logindto logindto,Model model,user user,HttpSession session)
	{
		String email=logindto.getEmail();
		String password=logindto.getPassword(); 
		List<userEntity> list= userRepository.findAll();
		for(userEntity user1:list)
		{
			System.out.println(user1.getName());
			if(user1.getEmail().equals(email) && user1.getPswd().equals(password))
			{
				session.setAttribute("user",email);
				model.addAttribute("name",user1.getName());
				return "home";
			}	
		}
		model.addAttribute("error","invalid email or password!");
		model.addAttribute("user1",new Logindto());
		return "login";
	}
	

}
