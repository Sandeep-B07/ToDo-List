package com.todo.Controller;


import java.beans.Beans;
import java.time.LocalTime;
import java.time.chrono.ChronoLocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.hibernate.type.descriptor.java.LocalTimeJavaType;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.todo.Binding.task;
import com.todo.Binding.user;
import com.todo.Entity.TaskEntity;
import com.todo.Entity.userEntity;
import com.todo.Repository.TaskRepository;
import com.todo.Repository.UserRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/tasks")
public class taskController {
	
	@Autowired
	private TaskRepository taskRepository;
	
	@Autowired
	private UserRepository userRepository;
	
	@GetMapping("/create")
	public String createtask(Model model)
	{
		model.addAttribute("todo",new task());
		return "create";	
	}
	
	@PostMapping("/save")
	public String savetask(Model model,task task,HttpSession session)
	{
		String email= (String)session.getAttribute("user");
		userEntity uentity = userRepository.findByEmail(email);
		TaskEntity entity=new TaskEntity();
		BeanUtils.copyProperties(task, entity);
		entity.setUserEntity(uentity);
		taskRepository.save(entity);
		model.addAttribute("msg","task added");
		model.addAttribute("name",uentity.getName());
		return "home";
	}
	
	@GetMapping("/show")
	public String showtask(Model model,HttpSession session)
	{
		String email=(String)session.getAttribute("user");
		List<TaskEntity> list = taskRepository.findByUserEntityEmail(email);
		model.addAttribute("shows",list);
		return "show";
	}
	
	@GetMapping("/logout")
	public String logout(Model model,HttpSession session)
	{
		session.invalidate();
		model.addAttribute("user",new user());
		return "register";
	}
	
}
