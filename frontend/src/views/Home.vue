<template>
  <div class="home">
    <!-- Banner -->
    <div class="banner">
      <div class="banner-content">
        <h1>欢迎来到在线教育平台</h1>
        <p>海量优质课程，助力你的学习之旅</p>
        <el-button type="primary" size="large" @click="$router.push('/courses')">
          浏览课程
        </el-button>
      </div>
    </div>

    <!-- 热门课程 -->
    <div class="section">
      <div class="section-header">
        <h2>热门课程</h2>
        <el-link type="primary" @click="$router.push('/courses')">查看更多 →</el-link>
      </div>
      
      <el-row :gutter="20" v-loading="loading">
        <el-col :span="6" v-for="course in courses" :key="course.id">
          <el-card class="course-card" shadow="hover" @click="$router.push(`/courses/${course.id}`)">
            <img :src="course.coverImage || '/default-course.jpg'" class="course-cover" />
            <div class="course-info">
              <h3>{{ course.title }}</h3>
              <p class="course-desc">{{ course.description }}</p>
              <div class="course-meta">
                <span><el-icon><User /></el-icon> {{ course.teacherName }}</span>
                <span><el-icon><UserFilled /></el-icon> {{ course.enrollmentCount }}</span>
              </div>
            </div>
          </el-card>
        </el-col>
      </el-row>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getCourseList } from '@/api/course'

const loading = ref(false)
const courses = ref([])

const loadCourses = async () => {
  loading.value = true
  try {
    const data = await getCourseList({ pageNum: 1, pageSize: 8 })
    courses.value = data.records || []
  } catch (error) {
    console.error('加载课程失败:', error)
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  loadCourses()
})
</script>

<style scoped>
.banner {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  padding: 80px 20px;
  text-align: center;
  margin-bottom: 40px;
}

.banner-content h1 {
  font-size: 48px;
  margin-bottom: 20px;
}

.banner-content p {
  font-size: 20px;
  margin-bottom: 30px;
}

.section {
  max-width: 1200px;
  margin: 0 auto 40px;
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.section-header h2 {
  font-size: 24px;
  color: #303133;
}

.course-card {
  cursor: pointer;
  margin-bottom: 20px;
  transition: transform 0.3s;
}

.course-card:hover {
  transform: translateY(-5px);
}

.course-cover {
  width: 100%;
  height: 160px;
  object-fit: cover;
  border-radius: 4px;
}

.course-info {
  padding: 12px 0;
}

.course-info h3 {
  font-size: 16px;
  margin-bottom: 8px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.course-desc {
  font-size: 14px;
  color: #909399;
  margin-bottom: 12px;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
}

.course-meta {
  display: flex;
  justify-content: space-between;
  font-size: 12px;
  color: #909399;
}

.course-meta span {
  display: flex;
  align-items: center;
  gap: 4px;
}
</style>
