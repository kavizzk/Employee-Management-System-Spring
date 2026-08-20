package com.employee.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.employee.entity.AssetRequest;
import com.employee.service.AssetService;
import com.employee.service.EmployeeService;

import jakarta.validation.Valid;

@Controller
public class AssetController {

    @Autowired
    private AssetService assetService;
    @Autowired
    private EmployeeService employeeService;
    @GetMapping("/assetForm/{id}")
    public String assetForm(@PathVariable("id") Integer id, Model model) {
        AssetRequest asset = new AssetRequest();
        asset.setEmployee(employeeService.getEmployeeById(id));
        model.addAttribute("asset", asset);
        return "assetForm";
    }
    @PostMapping("/requestAsset")
    public String requestAsset(@Valid @ModelAttribute("asset") AssetRequest asset,BindingResult result,Model model) {
        if (result.hasErrors()) {
            return "assetForm";
        }
        try {
            assetService.requestAsset(asset);
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "assetForm";
        }
        return "redirect:/assetHistory/" + asset.getEmployee().getId();
    }
    @GetMapping("/assetHistory/{id}")
    public String assetHistory(@PathVariable("id") Integer id,Model model) {
        model.addAttribute("assets",assetService.getAssetByEmployee(id));
        return "assetHistory";
    }
    @GetMapping("/assetRequests")
    public String assetRequests(@RequestParam(name = "page", defaultValue = "0") int page,Model model) {
        Page<AssetRequest> assetPage = assetService.getAssets(page);
        model.addAttribute("assets", assetPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", assetPage.getTotalPages());
        return "assetRequests";
    }
    @GetMapping("/deleteAsset/{id}")
    public String deleteAsset(@PathVariable("id") Integer id) {
        AssetRequest asset = assetService.getAssetById(id);
        assetService.deleteAsset(id);
        return "redirect:/assetHistory/" + asset.getEmployee().getId();
    }
}
