package org.example.todo.controllers;


import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.example.todo.dto.task.TaskDTO;
import org.example.todo.exception.TaskNotFoundException;
import org.example.todo.form.tasks.TaskForm;
import org.example.todo.form.tasks.TaskSearchForm;
import org.example.todo.services.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    /**
     * タスク一覧画面を表示する。
     *
     * @param searchForm 検索条件を保持するフォームオブジェクト
     * @param model      ビューに渡すデータを保持するオブジェクト
     * @return タスク一覧画面のテンプレート名
     */
    @GetMapping("")
    public String list(TaskSearchForm searchForm, Model model, HttpSession session) {
        // セッションからJWTトークンを取得
        String token = (String) session.getAttribute("jwtToken");
        if( token == null || token.isEmpty()) {
            // トークンがない場合はログイン画面にリダイレクト
            return "redirect:/login";
        }else {
                // 検索条件に一致するタスクを取得
              var taskList = taskService.find(searchForm.toEntity(), token)
                        .stream()
                        .map(TaskDTO::toDTO)
                        .toList();
                model.addAttribute("taskList", taskList);
                model.addAttribute("searchDTO", searchForm.toDTO());
                model.addAttribute("username", session.getAttribute("username"));
            return "tasks/list";
        }
    }

    /**
     * タスク詳細画面を表示する。
     *
     * @param taskId タスクのID
     * @param model  ビューに渡すデータを保持するオブジェクト
     * @return タスク詳細画面のテンプレート名
     * @throws TaskNotFoundException 指定されたIDのタスクが見つからない場合
     */
    @GetMapping("/{id}")
    public String showDetail(@PathVariable("id") long taskId, Model model, HttpSession session) {
        // セッションからJWTトークンを取得
        String token = (String) session.getAttribute("jwtToken");
        if( token == null || token.isEmpty()) {
            // トークンがない場合はログイン画面にリダイレクト
            return "redirect:/login";
        }else {
            // タスクIDに一致するタスクを取得
            var taskDTO = taskService.findById(taskId, token)
                    .map(TaskDTO::toDTO)
                    .orElseThrow(TaskNotFoundException::new);
            model.addAttribute("task", taskDTO);
            model.addAttribute("username", session.getAttribute("username"));
            return "tasks/detail";
        }
    }

    /**
     * タスク作成画面を表示する。
     *
     * @param form  タスク作成用のフォームオブジェクト
     * @param model ビューに渡すデータを保持するオブジェクト
     * @return タスク作成画面のテンプレート名
     */
    @GetMapping("/create")
    public String showCreate(@ModelAttribute TaskForm form, Model model, HttpSession session) {
        model.addAttribute("mode", "CREATE");
        model.addAttribute("username", session.getAttribute("username"));
        return "tasks/form";
    }

    /**
     * タスクを作成する。
     *
     * @param form          タスク作成用のフォームオブジェクト
     * @param bindingResult 入力値のバリデーション結果を保持するオブジェクト
     * @param model         ビューに渡すデータを保持するオブジェクト
     * @return タスク一覧画面へのリダイレクトURL
     */
    @PostMapping("/create")
    public String create(@Validated TaskForm form, BindingResult bindingResult, Model model, HttpSession session) {
        // セッションからJWTトークンを取得
        String token = (String) session.getAttribute("jwtToken");
        if( token == null || token.isEmpty()) {
            // トークンがない場合はログイン画面にリダイレクト
            return "redirect:/login";
        }else {
            if (bindingResult.hasErrors()) {
                return showCreate(form, model, session);
            }
            // タスクを作成
            taskService.create(form.toEntity(), token);
            return "redirect:/tasks";
        }
    }

    /**
     * タスク編集画面を表示する。
     *
     * @param id    タスクのID
     * @param model ビューに渡すデータを保持するオブジェクト
     * @return タスク編集画面のテンプレート名
     * @throws TaskNotFoundException 指定されたIDのタスクが見つからない場合
     */
    @GetMapping("/{id}/edit")
    public String showEdit(@PathVariable("id") long id,  Model model, HttpSession session) {
        // セッションからJWTトークンを取得
        String token = (String) session.getAttribute("jwtToken");
        if( token == null || token.isEmpty()) {
            // トークンがない場合はログイン画面にリダイレクト
            return "redirect:/login";
        }else {
            // タスクIDに一致するタスクを取得
            var form = taskService.findById(id, token)
                    .map(TaskForm::fromEntity)
                    .orElseThrow(TaskNotFoundException::new);
            model.addAttribute("taskForm", form);
            model.addAttribute("mode", "EDIT");
            model.addAttribute("username", session.getAttribute("username"));
            return "tasks/form";
        }
    }

    /**
     * タスクを更新する。
     *
     * @param id            更新対象のタスクのID
     * @param form          更新内容を保持するフォームオブジェクト
     * @param bindingResult 入力値のバリデーション結果を保持するオブジェクト
     * @param model         ビューに渡すデータを保持するオブジェクト
     * @return 更新が成功した場合はタスク詳細画面へのリダイレクトURL、
     *         バリデーションエラーがある場合はタスクフォーム画面のテンプレート名
     */
    @PostMapping("/edit/{id}")
    public String update(
            @PathVariable("id") long id,
            @Validated @ModelAttribute TaskForm form,
            BindingResult bindingResult,
            Model model, HttpSession session
    ) {
        // セッションからJWTトークンを取得
        String token = (String) session.getAttribute("jwtToken");
        if (token == null || token.isEmpty()) {
            // トークンがない場合はログイン画面にリダイレクト
            return "redirect:/login";
        }
            if (bindingResult.hasErrors()) {
                model.addAttribute("mode", "EDIT");
                return "tasks/form";
            }
            // タスクIDに一致するタスクを更新
            taskService.update(form.toEntity(id), token);
            return "redirect:/tasks/{id}";
    }

    /**
     * タスクを削除する。
     *
     * @param id 削除対象のタスクのID
     * @return タスク一覧画面へのリダイレクトURL
     */
    @PostMapping("/{id}")
    public String delete(@PathVariable("id") long id, HttpSession session) {
        // セッションからJWTトークンを取得
        String token = (String) session.getAttribute("jwtToken");
        if (token == null || token.isEmpty()) {
            // トークンがない場合はログイン画面にリダイレクト
            return "redirect:/login";
        }
        // タスクIDに一致するタスクを削除
        taskService.delete(id, token);
        return "redirect:/tasks";
    }

    /**
     * タスクを一括削除する。
     *
     * @param ids 削除対象のタスクのIDリスト
     *
     */
    @PostMapping("/deleteBatch")
    public String deleteBatch(@RequestParam List<Long> ids, HttpSession session) {
        // セッションからJWTトークンを取得
        String token = (String) session.getAttribute("jwtToken");
        if (token == null || token.isEmpty()) {
            // トークンがない場合はログイン画面にリダイレクト
            return "redirect:/login";
        }
        taskService.deleteBatch(ids, token);
        return "redirect:/tasks";
    }
}
