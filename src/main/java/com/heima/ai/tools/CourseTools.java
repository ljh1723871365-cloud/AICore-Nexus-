package com.heima.ai.tools;

import com.baomidou.mybatisplus.extension.conditions.query.QueryChainWrapper;
import com.heima.ai.entity.po.Course;
import com.heima.ai.entity.po.CourseReservation;
import com.heima.ai.entity.po.School;
import com.heima.ai.entity.query.CourseQuery;
import com.heima.ai.service.ICourseReservationService;
import com.heima.ai.service.ICourseService;
import com.heima.ai.service.ISchoolService;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Builder
public class CourseTools {

    private final ICourseService courseService;
    private final ISchoolService schoolService;
    private final ICourseReservationService courseReservationService;

    @Tool(description = "根据条件查询课程")
    public List<Course> queryCourse(@ToolParam(required = false, description = "课程查询条件") CourseQuery query) {
        QueryChainWrapper<Course> wrapper = courseService.query();
        wrapper
                .eq(query.getType() != null, "type", query.getType())
                .le(query.getEdu() != null, "edu", query.getEdu());
        if(query.getSorts() != null) {
            for (CourseQuery.Sort sort : query.getSorts()) {
                wrapper.orderBy(true, sort.getAsc(), sort.getField());
            }
        }
        return wrapper.list();
    }

    @Tool(description = "查询所有校区")
    public List<School> queryAllSchools() {
        return schoolService.list();
    }


    @Tool(description = "生成预约单,返回预约单号")
    public Integer createCourseReservation(
            @ToolParam(description = "预约课程") String course,
            @ToolParam(description = "学生姓名") String studentName,
            @ToolParam(description = "联系电话") String contactInfo,
            @ToolParam(description = "预约校区") String school,
            @ToolParam(description = "备注",required = false) String remark) {
        CourseReservation reservation = CourseReservation.builder()
                .course(course)
                .studentName(studentName)
                .contactInfo(contactInfo)
                .school(school)
                .remark(remark)
                .build();
        courseReservationService.save(reservation);
        return reservation.getId();
       }
}
