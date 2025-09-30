<template> 


    <div>
        <div class="row card-container">
            <div class="col attendance-card" v-for="attendance in attendances" :key="attendance.attendanceId">
                <div class="attendance-info">
                
                         <div class="attendance-image">
                            <img :src="require('@/assets/a01.png')" alt="Attendance image" class="attendance-img" />
                        </div>

        		<div class="attendance-name"><a :href="'#attendance/' +  attendance.attendanceId"  target="_blank" class="attendance-link">{{ attendance.isPresent }}</a></div>
		  	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        attendances: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.attendance-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.attendance-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.attendance-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.attendance-info {
    margin-top: 0px;
}

.attendance-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.attendance-details p {
    margin-top: 0px;
    text-align: left;
}

.attendance-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.attendance-image {
	height: 200px;

}

.attendance-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
