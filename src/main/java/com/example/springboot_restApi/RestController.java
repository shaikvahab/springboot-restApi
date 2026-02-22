package com.example.springboot_restApi;
import com.example.springboot_restApi.model.JobPost;
import com.example.springboot_restApi.services.JobServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Controller
@ResponseBody
public class RestController {

    @Autowired
    private JobServices services;

    @GetMapping("jobPosts")
    public List<JobPost> getAllJobs()
    {
        return services.getAllJobs();
    }

    @GetMapping("jobPost/{postId}")
    public JobPost getJob(@PathVariable ("postId") int postId)
    {
        return services.getJob(postId);
    }

    @GetMapping("jobPosts/keyWord/{keyWord}")
    public List<JobPost> searchByKeyword(@PathVariable("keyWord") String keyWord)
    {
        return services.searchByKeyWord(keyWord);
    }

    @PostMapping("jobPost")
    public void addJob( @RequestBody JobPost jobPost)
    {
        services.addJob(jobPost);
    }

    @PutMapping("jobPost")
    public JobPost updateJob( @RequestBody JobPost jobPost)
    {
        services.updateJob(jobPost);
        return services.getJob(jobPost.getPostId());
    }

    @DeleteMapping("jobPost/{postId}")
    public String deleteJob(@PathVariable ("postId")  int postId)
    {
        services.deleteJob(postId);
        return "Deleted";
    }

    @GetMapping("load")
    public String loadData()
    {
        services.load();
        return "success";
    }
}
